SUMMARY = "Converts pictures into ASCII art"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENCE;md5=d3230237c8137c4e844565a287f6d2e6"

PYPI_PACKAGE = "ascii_magic"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "d57716e4ea60d277c7429237431abe8058746c31435a660f0da1a3246d74c31e"

RDEPENDS:${PN} = " \
	python3-pillow \
"
