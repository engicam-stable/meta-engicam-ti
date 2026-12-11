FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append:am62xx-icore = " file://engicam-icore.cfg \
    file://0001-board-ti-am62x-environment-on-the-boot-MMC-device.patch \
"
