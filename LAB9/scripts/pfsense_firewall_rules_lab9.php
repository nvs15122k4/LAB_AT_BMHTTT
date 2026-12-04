<?php
require_once("config.inc");
require_once("filter.inc");
global $config;

function mk($if,$proto,$src,$srcport,$dst,$dstport,$desc,$type="pass",$log=false){
    $r = array();
    $r['type'] = $type;
    $r['interface'] = $if;
    $r['ipprotocol'] = 'inet';
    if($proto!=='any'){ $r['protocol']=$proto; }
    $r['source'] = $src;
    if($srcport) $r['source']['port']=$srcport;
    $r['destination'] = $dst;
    if($dstport) $r['destination']['port']=$dstport;
    $r['descr'] = $desc;
    if($log) $r['log'] = '';
    $r['tracker'] = (string) time().rand(100,999);
    $r['created'] = array('time'=>time(),'username'=>'admin');
    return $r;
}

$rules = array();
$rules[] = mk('opt1','tcp/udp', array('address'=>'10.9.0.100'), '', array('address'=>'10.9.0.10'), '53', 'LAB9 Victim -> resolver DNS');
$rules[] = mk('opt1','udp', array('address'=>'10.9.0.10'), '', array('address'=>'172.16.6.20'), '53', 'LAB9 Resolver -> legitimate AUTH-DNS');
$rules[] = mk('opt1','udp', array('address'=>'10.9.0.10'), '', array('address'=>'10.10.0.200'), '53', 'LAB9 After poison: resolver -> malicious NS');
$rules[] = mk('opt1','tcp', array('network'=>'opt1'), '', array('address'=>'10.10.0.200'), '80', 'LAB9 Victim verifies redirected web');
$rules[] = mk('opt1','any', array('network'=>'opt1'), '', array('network'=>'10.6.0.0/24'), '', 'LAB9 Protect LAB7/8 LAN', 'block', true);
$rules[] = mk('opt1','any', array('network'=>'opt1'), '', array('network'=>'192.168.56.0/24'), '', 'LAB9 Protect MGMT', 'block', true);
$rules[] = mk('opt1','any', array('network'=>'opt1'), '', array('any'=>''), '', 'LAB9 Default isolation DNSLAB', 'block', true);

$rules[] = mk('opt3','tcp/udp', array('address'=>'10.10.0.200'), '', array('address'=>'10.9.0.10'), '53', 'LAB9 Remote attacker triggers resolver');
$rules[] = mk('opt3','udp', array('address'=>'10.10.0.200'), '', array('address'=>'172.16.6.20'), '5300', 'LAB9 TXID race relay (lab only)');
$rules[] = mk('opt3','any', array('network'=>'opt3'), '', array('network'=>'10.6.0.0/24'), '', 'LAB9 Protect LAN', 'block', true);
$rules[] = mk('opt3','any', array('network'=>'opt3'), '', array('network'=>'192.168.56.0/24'), '', 'LAB9 Protect MGMT', 'block', true);
$rules[] = mk('opt3','any', array('network'=>'opt3'), '', array('any'=>''), '', 'LAB9 No WAN / no unrelated DMZ', 'block', true);

if (!is_array($config['filter']['rule'])) $config['filter']['rule'] = array();
foreach ($rules as $r) { $config['filter']['rule'][] = $r; }

write_config("LAB9 firewall policy matrix applied via script");
filter_configure();
echo "RULES_APPLIED:" . count($rules) . "\n";
