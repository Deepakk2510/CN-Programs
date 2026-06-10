# Create simulator object
set ns [new Simulator]

# Open trace file
set tf [open output.tr w]
$ns trace-all $tf

# Open NAM file
set nf [open output.nam w]
$ns namtrace-all $nf

# Create nodes
set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]

# Create links
$ns duplex-link $n0 $n1 1Mb 10ms DropTail
$ns duplex-link $n1 $n2 1Mb 10ms DropTail

# Set queue size
$ns queue-limit $n0 $n1 10

# Create TCP agent
set tcp [new Agent/TCP]
$ns attach-agent $n0 $tcp

# Create sink
set sink [new Agent/TCPSink]
$ns attach-agent $n2 $sink

# Connect agents
$ns connect $tcp $sink

# FTP Application
set ftp [new Application/FTP]
$ftp attach-agent $tcp

# Start and stop FTP
$ns at 0.5 "$ftp start"
$ns at 4.5 "$ftp stop"

# Finish procedure
proc finish {} {

    global ns tf nf

    $ns flush-trace

    close $tf
    close $nf

    exec nam output.nam &

    exit 0
}

# End simulation
$ns at 5.0 "finish"

# Run simulation
$ns run