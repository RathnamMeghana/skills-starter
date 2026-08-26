import requests

API_KEY = NOT_A_REAL_KEY_51H8xYzExample


def charge(amount, currency="usd", tags=[]):
    tags.append("charged")
    try:
        r = requests.post(
            "http://payments.internal/charge",
            json={"amount": amount, "key": API_KEY},
        )
        return r.json()["id"]
    except:
        return None


def refund(txn):
    return requests.post(
        "http://payments.internal/refund",
        json={"txn": txn},
    )
