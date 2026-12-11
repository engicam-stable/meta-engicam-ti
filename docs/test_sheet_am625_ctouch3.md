---
board: ctouch3
module: am625
---

# Test sheet i.Core AM625 C.TOUCH 3.1

## Test sheet

## Version: 1.0

## Preliminary

Creation of engicam-icore-image for sdcard booting and same image for eMMC programming.

--------------------------------------------------------------------------------------------------------

## Board Type: C.TOUCH 3.1

## SOM Type: i.Core AM625

![image](images/ctouch3.1.png)

--------------------------------------------------------------------------------------------------------

## U-boot tests

|                                       Test                                    | Status  |
|-------------------------------------------------------------------------------|---------|
| [eMMC Enviroment saving](#emmc-environment-saving)                            |   OK    |
| [Sdcard Enviroment saving](#sdcard-environment-saving)                        |   OK    |
| [Ethernet](#ethernet)                                                         |   TBT   |
| [Boot from eMMC](#boot-from-emmc)                                             |   OK    |
| [Boot from sdcard](#boot-from-sdcard)                                         |   OK    |
| [USB](#usb)                                                                   |   OK    |
| [Serial Download](#serial-download)                                           |   OK    |

## Test Notes:

### eMMC Environment saving

```bash
setenv serverip 192.168.2.93
saveenv
reset board
printenv serverip
```

### Sdcard environment saving

Close the connector JM1:

```bash
setenv serverip 192.168.2.93
saveenv
reset board
printenv serverip
```

### Ethernet

```bash
TBT
```

### Boot from eMMC

Open the connector JM1:

```bash
saveenv
```

The output should be:

```bash
Saving Environment to FAT... OK
```

### Boot from sdcard

Close the connector JM1:

```bash
saveenv
```

The output should be:

```bash
Saving Environment to FAT... OK
```

### USB

Plug USB storage devices in J17:

```bash
usb start
```

The output should be:

```bash
starting USB...
Starting the controller
USB XHCI 1.10
WARN endpoint is halted
WARN endpoint is halted
usb_new_device: Cannot read configuration, skipping device 058f:6387
Bus usb@31100000: 4 USB Device(s) found
       scanning usb for storage devices... 2 Storage Device(s) found
```

```bash
usb tree
```

The output should be (for example):

```bash
usb tree
USB device tree:
  1  Hub (5 Gb/s, 0mA)
  |  U-Boot XHCI Host Controller 
  |
  +-2  Hub (480 Mb/s, 2mA)
    |
    +-3  Mass Storage (480 Mb/s, 100mA)
    |    2199 Intenso Rainbow Line 3727021144EF661522963
    |  
    +-4  Mass Storage (480 Mb/s, 100mA)
         2199 Intenso Rainbow Line 3727007C8E73370223775
```

Once done do:

```bash
usb stop
```

```bash
stopping USB..
```

to safely remove storage devices.

### Serial Download

Close JM2 and keep JM1 open to enable serial download. Connect
the board with the source machine (i.e. the machine you are
downloading the images from) by using the board's OTG header (J8).

Power on the board.

```bash
sudo apt update && sudo apt install -y dfu-util
sudo dfu-util -R -a bootloader -D tiboot3-am62x-gp-evm.bin-usbdfu
sudo dfu-util -R -a tispl.bin  -D tispl.bin-usbdfu
sudo dfu-util -R -a u-boot.img -D u-boot.img-usbdfu

Then from the U-Boot serial console:

ums 0 mmc 0

The eMMC appears on the PC as /dev/sdX, and you write it as an SD:

sudo bmaptool copy engicam-icore-image-am62xx-icore.rootfs.wic.xz /dev/sdX

```

And wait for the download and flash of eMMC to finish.

--------------------------------------------------------------------------------------------------------

## Kernel Linux tests

| Status |              Test             | Note
|--------|-------------------------------|--------------------------------
|   OK   |        Ethernet 0 (J14)       | see [note1](#note-1)
|   OK   |        Ethernet 1 (J15)       | see [note1](#note-1)
|   OK   |          USB 2.0 (J17)        | tested with USB stick
|   OK   |      SD card (JM1 closed)     | boot system from SD card
|   OK   |      eMMC card (JM1 open)     | boot system from eMMC
|   OK   |     UART 232 ttyS3 (J18)      | see [note2](#note-2)
|   OK   |     UART 485 ttyLP4 (J18)     | see [note3](#note-3)
|   OK   |      Linux Console (J13)      |
|   TBT  |              WIFI             | see [note4](#note-4)
|   TBT  |           BLUETOOTH           | see [note5](#note-5)
|   OK   |              RTC              | see [note6](#note-6)
|   OK   |             Reboot            |
|   OK   |             LVDS (J3)         | see [note7](#note-7)
|   OK   |           Backlight           | see [note8](#note-8)
|   OK   |          Touchscreen          | see [note9](#note-9)
|   OK   |          Audio (J20)          | see [note10](#note-10)
|   N/A  |           HDMI (J2)           |
|   OK   |          CAN 0 (J19)         | see [note11](#note-11)
|   OK   |              GPU              | see [note12](#note-12)
|   N/A  |              VPU              | see [note13](#note-13)

--------------------------------------------------------------------------------------------------------

## Note

### Note 1

Connect board's ethernet with your machine's one.

On your machine launch iperf3 server by typing:

```bash
iperf3 -s
```

On board launch iperf3 in client mode:

```bash
iperf3 -c 192.168.10.1
```

Using the IP address of your server machine.

Output:

```bash
Connecting to host 192.168.10.1, port 5201
[  5] local 192.168.10.61 port 43686 connected to 192.168.10.1 port 5201
[ ID] Interval           Transfer     Bitrate         Retr  Cwnd
[  5]   0.00-1.00   sec   114 MBytes   955 Mbits/sec    0    397 KBytes
[  5]   1.00-2.00   sec   112 MBytes   940 Mbits/sec    1    322 KBytes
[  5]   2.00-3.00   sec   113 MBytes   945 Mbits/sec    0    351 KBytes
[  5]   3.00-4.00   sec   112 MBytes   941 Mbits/sec    0    376 KBytes
[  5]   4.00-5.00   sec   112 MBytes   938 Mbits/sec    0    382 KBytes
[  5]   5.00-6.00   sec   112 MBytes   940 Mbits/sec    0    382 KBytes
[  5]   6.00-7.00   sec   113 MBytes   947 Mbits/sec    1    334 KBytes
[  5]   7.00-8.00   sec   112 MBytes   942 Mbits/sec    0    346 KBytes
[  5]   8.00-9.00   sec   112 MBytes   940 Mbits/sec    1    321 KBytes
[  5]   9.00-10.00  sec   112 MBytes   940 Mbits/sec    0    321 KBytes
- - - - - - - - - - - - - - - - - - - - - - - - -
[ ID] Interval           Transfer     Bitrate         Retr
[  5]   0.00-10.00  sec  1.10 GBytes   943 Mbits/sec    3            sender
[  5]   0.00-10.01  sec  1.10 GBytes   941 Mbits/sec                  receiver

iperf Done.
```

### Note 2

Connect TX/RX PIN connector J18 to the UART 232 port
From terminal launch command:

```bash
test_serial ttyS3
```

Verify that the characters written from keyboard are echoed in terminal.

### Note 3

Tested with other RS485 device connected (J18) with command:

```bash
test_serial2 -d /dev/ttyS0 -b 115200

Device = /dev/ttyS0, Baudrate = 115200
Open Port
sent: [Test PACKETs 0#]
received: [Test PACKETs 1#]
sent: [Test PACKETs 1#]
received: [Test PACKETs 2#]
sent: [Test PACKETs 2#]
received: [Test PACKETs 3#]
sent: [Test PACKETs 3#]
received: [Test PACKETs 4#]
sent: [Test PACKETs 4#]
received: [Test PACKETs 5#]
sent: [Test PACKETs 5#]
received: [Test PACKETs 6#]
sent: [Test PACKETs 6#]
received: [Test PACKETs 7#]
sent: [Test PACKETs 7#]
received: [Test PACKETs 8#]
sent: [Test PACKETs 8#]
received: [Test PACKETs 9#]
sent: [Test PACKETs 9#]
received: [Test PACKETs 10#]
sent: [Test PACKETs 10#]
received: [Test PACKETs 11#]
sent: [Test PACKETs 11#]
received: [Test PACKETs 12#]
```

### Note 4

```bash
TBT
```

### Note 5

```bash
TBT
```

###  Note 6

Set a time and date to the clock:

```bash
date -s "2026-12-111"
hwclock -w && sync
```

Turn off the system and power it back on. Once it booted check that the date is the same:

```bash
hwclock
```

### Note 7

Tested with command:

```bash
export XDG_RUNTIME_DIR=/run/user/1000 WAYLAND_DISPLAY=wayland-1
gst-launch-1.0 videotestsrc ! video/x-raw,width=1024,height=600 ! waylandsink fullscreen=true
```

### Note 8

Tested with command:

```bash  
echo <n> > /sys/class/backlight/backlight/brightness
```

where n is an integer from 0 to 7

### Note 9

Tested with command:

```bash
evtest /dev/input/event0
```
### Note 10

```bash
amixer -c 0 sset 'ASI1 Sel' LeftRightDiv2
aplay /usr/share/sounds/alsa/Front_Center.wav
```

### Note 11

Connect J19 header to another board CAN header and configure related can links
on both ends of the connection:

End A:

```bash
ip link set can0 type can bitrate 125000
ip link set can0 up
candump can0
  can0  001   [1]  7B
cansend can0 123#DEADBEEF
```

Do the same from B to A (make B listen and A send a frame).

### Note 12

Use benchmark tool Glmark2:

```bash
export XDG_RUNTIME_DIR=/run/user/1000 WAYLAND_DISPLAY=wayland-1

glmark2-es2-wayland --fullscreen
```

### Note 13

```
N/A
```
