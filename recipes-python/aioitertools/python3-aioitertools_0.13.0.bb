SUMMARY = "Itertools and builtins for AsyncIO and mixed iterables"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f0c422eaa1f23d09f8203dc0af3e2d54"

PYPI_PACKAGE = "aioitertools"

SRC_URI += "file://0001-pyproject.toml-allow-building-with-flit_core-4.patch"
SRC_URI[sha256sum] = "620bd241acc0bbb9ec819f1ab215866871b4bbd1f73836a55f799200ee86950c"

inherit pypi python_flit_core
