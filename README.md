meta-engicam-ti
===============

Based on TI Processor SDK Linux 12.01.00.05 (Yocto Wrynose)
-----------------------------------------------------------

Host setup (Ubuntu 22.04 / 24.04):

```bash
sudo apt-get update
sudo apt-get -f -y install \
  git build-essential diffstat texinfo gawk chrpath socat doxygen \
  dos2unix python3 bison flex libssl-dev u-boot-tools mono-devel \
  mono-complete curl repo pseudo python3-sphinx \
  g++-multilib libc6-dev-i386 jq git-lfs pigz zstd liblz4-tool \
  cpio file lz4 debianutils iputils-ping python3-git python3-jinja2 \
  python3-subunit locales libacl1 unzip gcc python3-pip python3-pexpect \
  xz-utils wget bmap-tools
sudo locale-gen en_US.UTF-8
```

On Ubuntu 22.04 also install `python3-distutils` (the package no longer exists on 24.04).

Set `/bin/sh` to bash, answering **No** to the question:

```bash
sudo dpkg-reconfigure dash
```

Then download the Yocto project BSP based on Wrynose:

```bash
git clone https://git.ti.com/git/arago-project/oe-layersetup.git tisdk
cd tisdk
./oe-layertool-setup.sh -f configs/processor-sdk/processor-sdk-wrynose-12.01.00.05.03-config.txt
cd sources/
git clone https://github.com/engicam-stable/meta-engicam-ti.git -b wrynose
```


SOMs supported
--------------

- am62xx-icore (i.Core AM62, AM625 GP)


Boards supported
----------------

|         SOM          |                BOARD                |
|----------------------|-------------------------------------|
|     am62xx-icore     |[ctouch3.1 + YES7 display](docs/test_sheet_am625_ctouch3.md) |


Supported distros
-----------------

- arago: TI reference distro with Wayland/Weston and PowerVR GPU acceleration, no X11.

Images available
----------------

- engicam-icore-image: Weston with GPU acceleration, multimedia and tools to test the board peripherals.

First build
-----------
- [For am62xx-icore](#for-am62xx-icore)

For am62xx-icore
--------------
```bash
cd tisdk/build
. conf/setenv
bitbake-layers add-layer ../sources/meta-engicam-ti
MACHINE=am62xx-icore bitbake engicam-icore-image
```

The R5F boot loader (`am62xx-icore-k3r5` multiconfig) is built automatically.

Write the image on SD card or eMMC (the `.wic.bmap` file must be in the same directory):

```bash
cd deploy-ti/images/am62xx-icore
sudo bmaptool copy engicam-icore-image-am62xx-icore.rootfs.wic.xz /dev/sdX
```

Boot
----

- With the SD card inserted the board boots from SD card, otherwise from eMMC.
- The U-Boot environment (`saveenv`) is stored in `uboot.env` on the FAT boot
  partition of the device in use (SD card or eMMC).
