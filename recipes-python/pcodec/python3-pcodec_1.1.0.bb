SUMMARY = "Good compression for numerical sequences"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

DEPENDS = "python3-numpy-native python3-numpy"

require ${BPN}-crates.inc

inherit pypi cargo-update-recipe-crates python3native rust python_maturin
SRC_URI[sha256sum] = "71d306ff461d7089fcf578649212afc6f78307b2a78d9c44d819a7eddeb3bfd0"

RDEPENDS:${PN} = "python3-numpy"
