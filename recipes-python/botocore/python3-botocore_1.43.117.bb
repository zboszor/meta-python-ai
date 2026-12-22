SUMMARY = "The low-level, core functionality of boto 3."
HOMEPAGE = "https://github.com/boto/botocore"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=2ee41112a44fe7014dce33e26468ba93"

SRC_URI[sha256sum] = "71993702832cc37c2495048b9945f2929d306fccb3fb767e9964e437e637fa6c"

inherit pypi python_setuptools_build_meta

RDEPENDS:${PN} += " \
	python3-awscrt \
	python3-jmespath \
	python3-dateutil \
	python3-urllib3 \
"
