SUMMARY = "compiling Python code using LLVM"
LICENSE = "BSD-2-Clause AND BSD-3-Clause AND MIT"
LIC_FILES_CHKSUM = " \
	file://LICENSE;md5=d9bed34136e8491d5d792c7efc17f10c \
	file://LICENSES.third-party;md5=b5c6e034c796a55e98027b6bd95e1a56 \
"

DEPENDS = "python3-numpy-native openmp"

PYPI_PACKAGE = "numba"

inherit pypi cmake setuptools3

SRC_URI[sha256sum] = "9de461812470173a14eeb7e0bbd27c897dffe835402a33861166842fc5f6ea57"

export NUMBA_DISABLE_TBB = "1"

# Several extensions compile gufunc_scheduler.cpp to the same object file, which
# a parallel build corrupts.
PARALLEL_MAKE = ""

RDEPENDS:${PN} = " \
	python3-numpy \
	python3-llvmlite \
"

BBCLASSEXTEND = "native"
