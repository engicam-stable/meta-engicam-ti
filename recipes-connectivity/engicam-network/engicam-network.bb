SUMMARY = "Engicam i.Core AM62: DHCP on both Ethernet ports"
DESCRIPTION = "systemd-networkd configuration that brings up eth0 and eth1 \
with DHCPv4 at boot. Either port being online is enough for network-online.target."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://05-engicam-eth.network"

S = "${UNPACKDIR}"

inherit allarch

do_install() {
    install -d ${D}${sysconfdir}/systemd/network
    install -m 0644 ${S}/05-engicam-eth.network ${D}${sysconfdir}/systemd/network/
}

FILES:${PN} = "${sysconfdir}/systemd/network/05-engicam-eth.network"

RDEPENDS:${PN} = "systemd"
