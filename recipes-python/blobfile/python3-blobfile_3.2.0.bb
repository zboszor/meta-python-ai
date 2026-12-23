SUMMARY = "Read GCS, ABS and local paths with the same interface, clone of tensorflow.io.gfile"
LICENSE = "LicenseRef-PD"
LIC_FILES_CHKSUM = "file://LICENSE;md5=906b3f5f542bca77cd5dd18ede693457"

PYPI_PACKAGE = "blobfile"

inherit pypi python_setuptools_build_meta ptest-python-pytest

do_install_ptest:append() {
    # _ops_test.py needs accounts for the cloud storage services
    install -m 0644 ${S}/blobfile/_xml_test.py ${UNPACKDIR}/test_sign.py ${D}${PTEST_PATH}/
    sed -i "s/--automake/--automake test_sign.py _xml_test.py/" ${D}${PTEST_PATH}/run-ptest
}
SRC_URI += "\
    file://0001-Use-pycryptodome-instead-of-pycryptodomex.patch \
    file://test_sign.py \
"
SRC_URI[sha256sum] = "78514a9265b9aa7d4607042dc77c5e6461ab27036450ad8e1f6ef9a7f29bf958"

RDEPENDS:${PN} = " \
	python3-pycryptodome \
	python3-urllib3 \
    python3-lxml \
    python3-filelock \
"

RDEPENDS:${PN}-ptest += "python3-xmltodict"
