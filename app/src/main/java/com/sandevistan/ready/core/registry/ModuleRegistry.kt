package com.sandevistan.ready.core.registry

import com.sandevistan.ready.core.model.Capability
import com.sandevistan.ready.core.model.ImplementationStatus
import com.sandevistan.ready.core.model.ModuleDescriptor
import com.sandevistan.ready.core.model.OperatingMode

object ModuleRegistry {

    val modules: List<ModuleDescriptor> = listOf(
        ModuleDescriptor(
            id = "network",
            index = 1,
            name = "Network",
            codeName = "MOD_NET_01",
            category = "NETWORK OPERATIONS",
            description = "Subnet discovery, ARP scanner, local socket audit, TCP/UDP port mapping, and routing table triage.",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "net_lan_discovery",
                    name = "LAN Host Discovery",
                    requiredMode = OperatingMode.NON_ROOT,
                    requiredPermissions = listOf("android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"),
                    description = "ICMP and socket-based local network host sweep."
                ),
                Capability(
                    id = "net_port_map",
                    name = "TCP/UDP Port Prober",
                    requiredMode = OperatingMode.NON_ROOT,
                    requiredPermissions = listOf("android.permission.INTERNET"),
                    description = "Standard user-space connect sweep across defined port ranges."
                ),
                Capability(
                    id = "net_raw_sockets",
                    name = "Raw Packet Injection",
                    requiredMode = OperatingMode.ROOT,
                    description = "Low-level AF_PACKET packet fabrication (Future root optional)."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        ),
        ModuleDescriptor(
            id = "wireless",
            index = 2,
            name = "Wireless",
            codeName = "MOD_WLAN_02",
            category = "RADIO FREQUENCY",
            description = "802.11 BSSID analysis, RSSI degradation profiling, Bluetooth LE advertisement inspection.",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "wlan_bssid_audit",
                    name = "Wi-Fi Beacon Inspector",
                    requiredMode = OperatingMode.NON_ROOT,
                    requiredPermissions = listOf("android.permission.ACCESS_WIFI_STATE"),
                    description = "SSID, BSSID, security suite flags and frequency band extraction."
                ),
                Capability(
                    id = "wlan_ble_scanner",
                    name = "BLE Peripheral Surveyor",
                    requiredMode = OperatingMode.NON_ROOT,
                    requiredPermissions = listOf("android.permission.BLUETOOTH", "android.permission.BLUETOOTH_SCAN"),
                    description = "GATT service advertisements and proximity telemetry."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        ),
        ModuleDescriptor(
            id = "website",
            index = 3,
            name = "Website Security",
            codeName = "MOD_WEB_03",
            category = "APPLICATION SECURITY",
            description = "TLS cipher suite validation, X.509 certificate chain inspector, HTTP security headers, and DNS triage.",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "web_tls_audit",
                    name = "TLS Certificate Chain Verifier",
                    requiredMode = OperatingMode.NON_ROOT,
                    requiredPermissions = listOf("android.permission.INTERNET"),
                    description = "Handshake cipher negotiation, expiration timestamps, SAN entries."
                ),
                Capability(
                    id = "web_header_audit",
                    name = "HTTP Security Headers Evaluator",
                    requiredMode = OperatingMode.NON_ROOT,
                    requiredPermissions = listOf("android.permission.INTERNET"),
                    description = "HSTS, CSP, X-Frame-Options, and CORS policy audit."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        ),
        ModuleDescriptor(
            id = "password",
            index = 4,
            name = "Password Laboratory",
            codeName = "MOD_PASS_04",
            category = "AUTHENTICATION & ENTROPY",
            description = "Shannon entropy calculation, password strength modeling, rule-based mutation, and hash identifier.",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "pass_entropy",
                    name = "Entropy Calculator",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Calculates character bit entropy and dictionary resistance score."
                ),
                Capability(
                    id = "pass_hash_id",
                    name = "Cryptographic Hash Identifier",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Pattern matching for MD5, SHA1, SHA256, bcrypt, NTLM, argon2."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        ),
        ModuleDescriptor(
            id = "crypto",
            index = 5,
            name = "Cryptography",
            codeName = "MOD_CRYP_05",
            category = "CRYPTOGRAPHIC PRIMITIVES",
            description = "Symmetric cipher primitives (AES-GCM, ChaCha20), RSA/ECC key generator, and encoding utility (Base64/Hex/Rot).",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "crypto_primitives",
                    name = "Cipher Sandbox",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Hardware-backed AndroidKeyStore and Java Cryptography Architecture workbench."
                ),
                Capability(
                    id = "crypto_encodings",
                    name = "Data Converter / Matrix",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Binary, Hex, Base32, Base64, URL-encode, Morse transform."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        ),
        ModuleDescriptor(
            id = "forensics",
            index = 6,
            name = "Digital Forensics",
            codeName = "MOD_FOR_06",
            category = "INCIDENT RESPONSE & TRIAGE",
            description = "File metadata analysis, EXIF extraction, SQLite structure inspection, and hash verification.",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "for_exif",
                    name = "EXIF Metadata Extractor",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Scans image headers for geolocation coordinates, hardware serials, and timestamps."
                ),
                Capability(
                    id = "for_hash_verify",
                    name = "Binary Integrity Verifier",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Computes SHA-256 and SHA-512 hashes of local target binaries."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        ),
        ModuleDescriptor(
            id = "ctf",
            index = 7,
            name = "CTF Toolkit",
            codeName = "MOD_CTF_07",
            category = "SECURITY CHALLENGES",
            description = "Multi-cipher XOR solver, steganography plane decoder, regex test bench, and shellcode op-code visualizer.",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "ctf_xor_solver",
                    name = "Single-byte / Multi-byte XOR Brute",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Frequency analysis for English text over XOR ciphertext."
                ),
                Capability(
                    id = "ctf_opcode_view",
                    name = "ARM64 Opcode Visualizer",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Disassembles raw hex bytes into AArch64 mnemonic representations."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        ),
        ModuleDescriptor(
            id = "hardware",
            index = 8,
            name = "Hardware / IR",
            codeName = "MOD_HW_08",
            category = "PHYSICAL INTERFACES",
            description = "Consumer IR blaster transmission protocols (NEC/RC5/Sony), USB-OTG serial terminal, and sensor telemetry.",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "hw_ir_transmit",
                    name = "Consumer IR Transceiver",
                    requiredMode = OperatingMode.NON_ROOT,
                    requiredPermissions = listOf("android.permission.TRANSMIT_IR"),
                    description = "Transmits frequency-modulated pulses using device ConsumerIrManager if present."
                ),
                Capability(
                    id = "hw_sensor_telemetry",
                    name = "Sensor Matrix Telemetry",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Live readouts from magnetometer, accelerometer, barometer, light sensors."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        ),
        ModuleDescriptor(
            id = "reports",
            index = 9,
            name = "Reports",
            codeName = "MOD_REP_09",
            category = "AUDIT & EXPORT",
            description = "Audit log compilation, sanitized JSON/Markdown operation summary generation, cryptographic session signing.",
            defaultMode = OperatingMode.NON_ROOT,
            capabilities = listOf(
                Capability(
                    id = "rep_markdown_export",
                    name = "Audit Report Compiler",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Generates standardized Markdown report for security audit findings."
                ),
                Capability(
                    id = "rep_log_integrity",
                    name = "Cryptographic Log Hasher",
                    requiredMode = OperatingMode.NON_ROOT,
                    description = "Chains SHA-256 hashes of past activity entries for tamper detection."
                )
            ),
            status = ImplementationStatus.NOT_IMPLEMENTED
        )
    )

    fun getById(id: String): ModuleDescriptor? = modules.firstOrNull { it.id.equals(id, ignoreCase = true) }
}
