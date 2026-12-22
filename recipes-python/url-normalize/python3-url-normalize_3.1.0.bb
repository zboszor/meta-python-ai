SUMMARY = "URL normalization for Python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=0355248f9f4025eb234b21ac43b9ad7a"

DEPENDS = "python3-setuptools-scm-native python3-wheel-native"

PYPI_PACKAGE = "url_normalize"

inherit pypi python_setuptools_build_meta
SRC_URI[sha256sum] = "138912833c0005ec77e756ec220590f8971ff046227280790ceb00f5ab9d56b6"

RDEPENDS:${PN} = " \
	python3-idna \
"
