SUMMARY = "Async client for aws services using botocore and aiohttp"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=76a50c3a435c21e0f6c546b5a39fbdc2"

PYPI_PACKAGE = "aiobotocore"

inherit pypi python_hatchling

DEPENDS += "python3-hatch-fancy-pypi-readme-native"
SRC_URI[sha256sum] = "35480ef11c51e23087273b85d97f80da2f356a46ce5f3fb88e24483cd343ffdb"

RDEPENDS:${PN} = " \
	python3-aiohttp \
	python3-aioitertools \
	python3-botocore \
	python3-dateutil \
	python3-jmespath \
	python3-multidict \
	python3-wrapt \
	python3-awscli \
	python3-boto3 \
"
