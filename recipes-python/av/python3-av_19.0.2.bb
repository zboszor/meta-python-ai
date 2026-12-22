SUMMARY = "Pythonic bindings for FFmpeg's libraries."
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=a9c4cea4308c4521674ecd7c3255d8af"

DEPENDS = "python3-cython-native ffmpeg"

inherit pypi python_setuptools_build_meta pkgconfig

SRC_URI[sha256sum] = "bebbc52598886480f4d861c575dc2b020785d6c04e1308680ddcc545e1b94c66"

RDEPENDS:${PN} = "ffmpeg"
