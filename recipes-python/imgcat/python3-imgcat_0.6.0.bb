SUMMARY = "imgcat in Python (for iTerm2)"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ccf2ff3fa117765147a53d20e6e7107b"
DEPENDS = "python3-pytest-runner-native"

inherit pypi setuptools3_legacy

SRC_URI[sha256sum] = "b3547b68adb3f1f9b611390e804c94ebd464a215858543cbf97df86fbcd7935c"

SRC_URI += "file://disable-pytest-runner-version.patch"
