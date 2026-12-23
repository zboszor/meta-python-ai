from Crypto.Hash import SHA256
from Crypto.PublicKey import RSA
from Crypto.Signature import pkcs1_15

from blobfile import _gcp


def test_sign():
    key = RSA.generate(2048)
    signature = _gcp._sign(key.export_key().decode(), b"message")
    pkcs1_15.new(key.public_key()).verify(SHA256.new(b"message"), signature)
