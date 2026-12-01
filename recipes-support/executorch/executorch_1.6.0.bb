SUMMARY = "On-device AI inference runtime for PyTorch models"
DESCRIPTION = "ExecuTorch is PyTorch's runtime for running exported models \
(.pte files) on mobile and embedded devices. This recipe builds the C++ \
runtime as a shared library together with the portable and quantized \
operator libraries."
HOMEPAGE = "https://github.com/pytorch/executorch"
SECTION = "libs"

# ExecuTorch itself (including the c10 headers vendored from PyTorch) is
# BSD-3-Clause. The bundled flatcc runtime (libflatccrt, linked into
# libexecutorch_etdump) is Apache-2.0.
LICENSE = "BSD-3-Clause AND Apache-2.0"
LIC_FILES_CHKSUM = " \
	file://LICENSE;md5=da6742972636cd56d418bee2df32b873 \
	file://third-party/flatcc/LICENSE;md5=b3d8fb7158bf7e2600ba3191428dc4ef \
"

SRC_URI = " \
	git://github.com/pytorch/executorch.git;protocol=https;name=executorch;branch=release/1.6;tag=v${PV};destsuffix=executorch \
	git://github.com/dvidelabs/flatcc.git;protocol=https;name=flatcc;nobranch=1;destsuffix=executorch/third-party/flatcc \
	git://github.com/nlohmann/json.git;protocol=https;name=json;nobranch=1;destsuffix=executorch/third-party/json \
	git://github.com/gflags/gflags.git;protocol=https;name=gflags;nobranch=1;destsuffix=executorch/third-party/gflags \
	git://github.com/Maratyszcza/FXdiv.git;protocol=https;name=fxdiv;nobranch=1;destsuffix=executorch/backends/xnnpack/third-party/FXdiv \
	${@bb.utils.contains_any('PACKAGECONFIG', 'python xnnpack', '${THREADPOOL_SRC_URI}', '', d)} \
	${@bb.utils.contains('PACKAGECONFIG', 'python', '${PYBIND11_SRC_URI}', '', d)} \
	${@bb.utils.contains('PACKAGECONFIG', 'xnnpack', '${XNNPACK_SRC_URI}', '', d)} \
"

# The Python bindings and the XNNPACK delegate need the ExecuTorch
# threadpool, which is built on pthreadpool (with FXdiv) and cpuinfo.
THREADPOOL_SRC_URI = " \
	git://github.com/google/pthreadpool.git;protocol=https;name=pthreadpool;nobranch=1;destsuffix=executorch/backends/xnnpack/third-party/pthreadpool \
	git://github.com/pytorch/cpuinfo.git;protocol=https;name=cpuinfo;nobranch=1;destsuffix=executorch/backends/xnnpack/third-party/cpuinfo \
"

# Python bindings also need pybind11.
PYBIND11_SRC_URI = "git://github.com/pybind/pybind11.git;protocol=https;name=pybind11;nobranch=1;destsuffix=executorch/third-party/pybind11"

# XNNPACK uses the KleidiAI micro-kernels on aarch64.
XNNPACK_SRC_URI = " \
	git://github.com/google/XNNPACK.git;protocol=https;name=xnnpack;nobranch=1;destsuffix=executorch/backends/xnnpack/third-party/XNNPACK \
	${KLEIDIAI_SRC_URI} \
"
KLEIDIAI_SRC_URI = ""
KLEIDIAI_SRC_URI:aarch64 = "git://gitlab.arm.com/kleidi/kleidiai.git;protocol=https;name=kleidiai;nobranch=1;destsuffix=executorch/backends/xnnpack/third-party/kleidiai"

LICENSE .= "${@bb.utils.contains_any('PACKAGECONFIG', 'python xnnpack', ' AND BSD-2-Clause AND MIT', '', d)}"
LIC_FILES_CHKSUM += " \
	${@bb.utils.contains_any('PACKAGECONFIG', 'python xnnpack', '${THREADPOOL_LIC_FILES_CHKSUM}', '', d)} \
	${@bb.utils.contains('PACKAGECONFIG', 'python', 'file://third-party/pybind11/LICENSE;md5=774f65abd8a7fe3124be2cdf766cd06f', '', d)} \
	${@bb.utils.contains('PACKAGECONFIG', 'xnnpack', '${XNNPACK_LIC_FILES_CHKSUM}', '', d)} \
"
THREADPOOL_LIC_FILES_CHKSUM = " \
	file://backends/xnnpack/third-party/pthreadpool/LICENSE;md5=1609499688b503850848d795dce4da2d \
	file://backends/xnnpack/third-party/cpuinfo/LICENSE;md5=cabca80e8e4a4bbe90e9a4b4ad53f5f4 \
	file://backends/xnnpack/third-party/FXdiv/LICENSE;md5=0c2eed7ba400a6fea8fec2a582b177e8 \
"
XNNPACK_LIC_FILES_CHKSUM = " \
	file://backends/xnnpack/third-party/XNNPACK/LICENSE;md5=afa8f8a91390ab659c837da57124977c \
	${KLEIDIAI_LIC_FILES_CHKSUM} \
"
KLEIDIAI_LIC_FILES_CHKSUM = ""
KLEIDIAI_LIC_FILES_CHKSUM:aarch64 = "file://backends/xnnpack/third-party/kleidiai/LICENSES/Apache-2.0.txt;md5=c846ebb396f8b174b10ded4771514fcc"

SRCREV_FORMAT = "executorch"
SRCREV_executorch = "4776f71b6f0daa5dfc7d758d5836fc1cc0d40154"

# git submodule commit IDs at the v${PV} tag
SRCREV_flatcc = "896db54787e8b730a6be482c69324751f3f5f117"
SRCREV_json = "ac0133ea89a8fd730a9cc9649c5226a9995dc3e1"
SRCREV_gflags = "a738fdf9338412f83ab3f26f31ac11ed3f3ec4bd"
SRCREV_fxdiv = "b408327ac2a15ec3e43352421954f5b1967701d1"
SRCREV_pybind11 = "d03662f0984f652b60e7ddce53d3868002275197"
SRCREV_pthreadpool = "a56dcd79c699366e7ac6466792c3025883ff7704"
SRCREV_cpuinfo = "f9a03241f8c3d4ed0c9728f5d70bff873d43d4e0"
SRCREV_xnnpack = "92a7ad501b9516f9fecae119e0146dd1f58e54c1"

# From XNNPACK's cmake/DownloadKleidiAI.cmake
SRCREV_kleidiai = "b87ef9c94f45f11c81a6b1fdaed1b2b45ea58c0c"

S = "${UNPACKDIR}/executorch"

UPSTREAM_CHECK_GITTAGREGEX = "v(?P<pver>\d+(\.\d+)+)$"

DEPENDS = " \
	flatbuffers \
	flatbuffers-native \
	flatcc-native \
	python3-pytorch-native \
	python3-pyyaml-native \
	python3-typing-extensions-native \
"

PACKAGECONFIG ??= "python xnnpack"
PACKAGECONFIG[python] = "-DEXECUTORCH_BUILD_PYBIND=ON,-DEXECUTORCH_BUILD_PYBIND=OFF,python3"
PACKAGECONFIG[xnnpack] = "-DEXECUTORCH_BUILD_XNNPACK=ON -DKLEIDIAI_SOURCE_DIR=${S}/backends/xnnpack/third-party/kleidiai,-DEXECUTORCH_BUILD_XNNPACK=OFF"

inherit cmake python3native ${@bb.utils.contains('PACKAGECONFIG', 'python', 'python3targetconfig', '', d)}

EXTRA_OECMAKE = " \
	-DCMAKE_BUILD_TYPE=RelWithDebInfo \
	-DPYTHON_EXECUTABLE=${PYTHON} \
	-DFLATC_EXECUTABLE=${STAGING_BINDIR_NATIVE}/flatc \
	-DFLATCC_EXECUTABLE=${STAGING_BINDIR_NATIVE}/flatcc \
	-DEXECUTORCH_ENABLE_LOGGING=ON \
	-DEXECUTORCH_ENABLE_PROGRAM_VERIFICATION=ON \
	-DEXECUTORCH_BUILD_SHARED=ON \
	-DEXECUTORCH_BUILD_PORTABLE_OPS=ON \
	-DEXECUTORCH_BUILD_KERNELS_QUANTIZED=ON \
	-DEXECUTORCH_BUILD_KERNELS_OPTIMIZED=OFF \
	-DEXECUTORCH_BUILD_EXTENSION_DATA_LOADER=ON \
	-DEXECUTORCH_BUILD_EXTENSION_FLAT_TENSOR=ON \
	-DEXECUTORCH_BUILD_EXTENSION_MODULE=ON \
	-DEXECUTORCH_BUILD_EXTENSION_NAMED_DATA_MAP=ON \
	-DEXECUTORCH_BUILD_EXTENSION_TENSOR=ON \
	-DEXECUTORCH_BUILD_EXECUTOR_RUNNER=OFF \
	-DEXECUTORCH_BUILD_TESTS=OFF \
	-DEXECUTORCH_BUILD_PTHREADPOOL=${@bb.utils.contains_any('PACKAGECONFIG', 'python xnnpack', 'ON', 'OFF', d)} \
	-DEXECUTORCH_BUILD_CPUINFO=${@bb.utils.contains_any('PACKAGECONFIG', 'python xnnpack', 'ON', 'OFF', d)} \
"

# CMake installs the bindings below ${prefix}, which is the wheel layout.
# Move them into site-packages with the two Python modules that wrap
# them and point the exported CMake target at the new location.
do_install:append() {
	if ${@bb.utils.contains('PACKAGECONFIG', 'python', 'true', 'false', d)}; then
		pybind=${PYTHON_SITEPACKAGES_DIR}/executorch/extension/pybindings
		install -d ${D}$pybind ${D}${PYTHON_SITEPACKAGES_DIR}/executorch/runtime
		mv ${D}${prefix}/executorch/extension/pybindings/*.so ${D}$pybind/
		install -m 0644 ${S}/extension/pybindings/portable_lib.py ${D}$pybind/
		install -m 0644 ${S}/runtime/__init__.py ${D}${PYTHON_SITEPACKAGES_DIR}/executorch/runtime/
		rm -r ${D}${prefix}/executorch
		sed -i -e "s#\${_IMPORT_PREFIX}/executorch/extension/pybindings/#\${_IMPORT_PREFIX}/${@os.path.relpath(d.getVar('PYTHON_SITEPACKAGES_DIR'), d.getVar('prefix'))}/executorch/extension/pybindings/#g" \
			${D}${libdir}/cmake/ExecuTorch/ExecuTorchTargets-*.cmake
	fi
	if ${@bb.utils.contains_any('PACKAGECONFIG', 'python xnnpack', 'true', 'false', d)}; then
		rm -r ${D}${libdir}/cpuinfo.h ${D}${libdir}/pkgconfig/libcpuinfo.pc ${D}${datadir}/cpuinfo
		rmdir --ignore-fail-on-non-empty ${D}${datadir}
	fi
}

PACKAGES =+ "${PN}-portable-ops ${PN}-quantized-ops"
FILES:${PN}-portable-ops = "${libdir}/libexecutorch_portable_ops${SOLIBS}"
FILES:${PN}-quantized-ops = "${libdir}/libexecutorch_quantized_ops${SOLIBS}"
RDEPENDS:${PN}-dev += "${PN}-portable-ops ${PN}-quantized-ops"
PACKAGES =+ "${PN}-backend-xnnpack"
FILES:${PN}-backend-xnnpack = "${libdir}/libexecutorch_backend_xnnpack${SOLIBS}"
RDEPENDS:${PN}-dev += "${@bb.utils.contains('PACKAGECONFIG', 'xnnpack', '${PN}-backend-xnnpack', '', d)}"

PACKAGES =+ "python3-${PN}-runtime"
SUMMARY:python3-${PN}-runtime = "ExecuTorch runtime Python bindings"
FILES:python3-${PN}-runtime = "${PYTHON_SITEPACKAGES_DIR}/executorch"
RDEPENDS:python3-${PN}-runtime = "python3-core python3-logging"
# Recommend ctypes as that's the usual way of triggering backends like
# Mesa's libtorx.
RRECOMMENDS:python3-${PN}-runtime = "python3-ctypes"

# The exported static XNNPACK target lists XNNPACK's CMake object
# libraries which are installed as .o files
FILES:${PN}-staticdev += "${libdir}/objects-*"
