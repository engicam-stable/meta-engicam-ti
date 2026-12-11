FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append:am62xx-icore = " \
    file://0001-arm64-dts-ti-add-Engicam-i.Core-AM62-C.TOUCH-3.1-YES7.patch \
    file://0002-arm64-defconfig-enable-Engicam-i.Core-AM62-drivers.patch \
    file://engicam-icore.cfg \
"

KERNEL_CONFIG_FRAGMENTS:append:am62xx-icore = " ${UNPACKDIR}/engicam-icore.cfg"
