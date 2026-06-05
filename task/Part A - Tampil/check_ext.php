<?php
echo "PHP Version: " . phpversion() . "\n";
echo "MySQLi Extension: " . (extension_loaded('mysqli') ? 'INSTALLED' : 'NOT INSTALLED') . "\n";
echo "JSON Extension: " . (extension_loaded('json') ? 'INSTALLED' : 'NOT INSTALLED') . "\n";
?>