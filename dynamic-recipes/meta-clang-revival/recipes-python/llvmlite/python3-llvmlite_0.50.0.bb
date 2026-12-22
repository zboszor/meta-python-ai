SUMMARY = "lightweight wrapper around basic LLVM functionality"
LICENSE = "BSD-2-Clause AND Apache-2.0 WITH LLVM-exception"
LIC_FILES_CHKSUM = " \
	file://LICENSE;md5=57c7cdf8c8d2dcbc7528fe68e52b3a17 \
	file://LICENSE.thirdparty;md5=6942af3a9e3217451aceefd9432a6398"

DEPENDS = "clang22-native clang22"

PYPI_PACKAGE = "llvmlite"

inherit pypi cmake setuptools3

SRC_URI[sha256sum] = "f2a2cd6ec9ffcc1b7147dea0d7a49efebf17a2b434e0c2844fe175999d571eb4"

CXXFLAGS += "-I${STAGING_INCDIR}/${PYTHON_DIR}"

export CMAKE_ARGS = "-DCMAKE_TOOLCHAIN_FILE=${WORKDIR}/toolchain.cmake"

BBCLASSEXTEND = "native"
