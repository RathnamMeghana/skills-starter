import os
import logging
from typing import Optional

import requests

logger = logging.getLogger(__name__)

API_KEY = os.environ["PAYMENTS_API_KEY"]  # Fix 9: load from environment variable

PAYMENTS_BASE_URL = os.environ.get("PAYMENTS_BASE_URL", "https://payments.internal")
REQUEST_TIMEOUT = 5


def charge(
    amount: float,
    currency: str = "usd",
    tags: Optional[list] = None,  # Fix 10: no mutable default argument
) -> str:
    """Charge a payment and return the transaction ID.

    Args:
        amount: The amount to charge. Must be positive.
        currency: ISO currency code. Defaults to "usd".
        tags: Optional list of tags to associate with the charge.

    Returns:
        The transaction ID from the payment provider.

    Raises:
        ValueError: If amount is not positive or currency is empty.
        requests.RequestException: If the payment request fails.
    """
    if not isinstance(amount, (int, float)) or amount <= 0:
        raise ValueError(f"amount must be a positive number, got {amount}")
    if not currency or not isinstance(currency, str):
        raise ValueError(f"currency must be a non-empty string, got {currency!r}")

    if tags is None:
        tags = []
    tags.append("charged")

    try:
        response = requests.post(
            f"{PAYMENTS_BASE_URL}/charge",  # Fix 11: HTTPS
            json={"amount": amount, "currency": currency, "tags": tags},
            headers={"Authorization": f"Bearer {API_KEY}"},  # Fix 12: key in header, not body
            timeout=REQUEST_TIMEOUT,  # Fix 12: timeout set
        )
        response.raise_for_status()
        return response.json()["id"]
    except requests.RequestException as exc:  # Fix 13: catch specific exception
        logger.error(
            "Payment charge failed: amount=%s currency=%s error=%s",
            amount,
            currency,
            exc,
        )
        raise


def refund(txn: str) -> dict:
    """Refund a previously charged transaction.

    Args:
        txn: The transaction ID to refund. Must be a non-empty string.

    Returns:
        The JSON response from the payment provider.

    Raises:
        ValueError: If txn is empty or not a string.
        requests.RequestException: If the refund request fails.
    """
    if not txn or not isinstance(txn, str):
        raise ValueError(f"txn must be a non-empty string, got {txn!r}")

    try:
        response = requests.post(
            f"{PAYMENTS_BASE_URL}/refund",  # Fix 14: HTTPS
            json={"txn": txn},
            headers={"Authorization": f"Bearer {API_KEY}"},
            timeout=REQUEST_TIMEOUT,  # Fix 14: timeout set
        )
        response.raise_for_status()
        return response.json()
    except requests.RequestException as exc:  # Fix 14: proper error handling
        logger.error("Payment refund failed: txn=%s error=%s", txn, exc)
        raise
