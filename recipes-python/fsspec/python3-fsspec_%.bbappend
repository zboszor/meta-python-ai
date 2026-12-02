PV = "2026.9.0"
SRC_URI[sha256sum] = "0f08147951c8cb31d844c3547d631053b127863b60be04cf06e121333ee0e2fe"

RDEPENDS:${PN} += " \
	python3-dask \
	python3-distributed \
	python3-requests \
	python3-aiohttp \
	python3-paramiko \
	python3-s3fs \
	python3-libarchive-c \
	python3-tqdm \
	python3-pyarrow \
	python3-libarchive-c \
"
