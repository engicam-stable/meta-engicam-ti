SUMMARY = "Engicam i.Core AM62 image"
DESCRIPTION = "Lean image for the Engicam i.Core AM62: Weston with PowerVR \
GPU acceleration and tools to test the board peripherals. \
No TI demo launcher, containers or network servers."

require recipes-core/images/arago-image.inc

IMAGE_FEATURES += "package-management splash ssh-server-openssh"

SYSTEMD_DEFAULT_TARGET = "graphical.target"

ENGICAM_BASE = " \
    kernel-modules \
    resize-rootfs \
    engicam-network \
    udev-extraconf \
    bash \
    less \
    nano \
    vim \
    file \
    tree \
    rsync \
    curl \
    htop \
    lsof \
    procps \
    util-linux \
    openssh-sftp-server \
"

ENGICAM_GRAPHICS = " \
    packagegroup-arago-graphics \
    ti-img-rogue-umlibs \
    ti-img-rogue-umlibs-firmware \
    kmsxx \
    libdrm-tests \
    fbset \
"

ENGICAM_MULTIMEDIA = " \
    alsa-utils \
    alsa-state \
    gstreamer1.0 \
    gstreamer1.0-plugins-base-meta \
    gstreamer1.0-plugins-good-meta \
    gstreamer1.0-plugins-bad-meta \
    v4l-utils \
"

ENGICAM_TEST_TOOLS = " \
    i2c-tools \
    spitools \
    can-utils \
    libgpiod-tools \
    devmem2 \
    evtest \
    picocom \
    serialtools \
    usbutils \
    mmc-utils \
    mtd-utils \
    e2fsprogs \
    dosfstools \
    parted \
    hdparm \
    fio \
    memtester \
    stress-ng \
    rt-tests \
    iproute2 \
    ethtool \
    phytool \
    net-tools \
    tcpdump \
    iperf3 \
    lmsensors-sensors \
    dtc \
    strace \
    gdb \
    gdbserver \
"

IMAGE_INSTALL += " \
    ${ENGICAM_BASE} \
    ${ENGICAM_GRAPHICS} \
    ${ENGICAM_MULTIMEDIA} \
    ${ENGICAM_TEST_TOOLS} \
"
