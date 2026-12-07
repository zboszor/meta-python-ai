SUMMARY = "Easily grab frames from cameras or streams"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=eb196fd398efe7e557ad417ec22c945e"

inherit python_poetry_core

SRC_URI = "git://github.com/groundlight/framegrab.git;protocol=https;branch=main"
SRCREV = "17f550890b33925cbd92cf997776e64600954f87"

SRC_URI += "file://0001-Revert-fixing-ascii-magic-to-2.3.patch"
SRC_URI += "file://89.patch"

RDEPENDS:${PN} = " \
	python3-opencv \
	python3-pyyaml \
	python3-imgcat \
	python3-click \
	python3-ascii-magic \
	python3-onvif-python \
	python3-pydantic \
"

# No optional camera modules for now.
