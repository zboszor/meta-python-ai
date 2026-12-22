SUMMARY = "Universal Command Line Environment for AWS."
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=7970352423db76abb33cbe303884afbf"

PYPI_PACKAGE = "awscli"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "9b1146f4159bdf98688d900e2ffd0ac05c18f7fb28641c6b0817e64574e3ce1f"

RDEPENDS:${PN} = " \
	python3-colorama \
	python3-dateutil \
	python3-docutils \
	python3-jmespath \
	python3-pyyaml \
	python3-rsa \
	python3-urllib3 \
"
