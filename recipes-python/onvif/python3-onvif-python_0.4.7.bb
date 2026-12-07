SUMMARY = "A Python Library + CLI for ONVIF-compliant devices"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=e2f0c91d6e4a8926ba01e6dedda98ecc"

PYPI_PACKAGE = "onvif_python"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "e4b024a185d3449cd2c2edea5c2f78ca66db2d559db5928b6afad0fd9cd01a01"

SRC_URI += "file://lower-min-wheel-version.patch"

RDEPENDS:${PN} = " \
	python3-zeep \
	python3-requests \
"
