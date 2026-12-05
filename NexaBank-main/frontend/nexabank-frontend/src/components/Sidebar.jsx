
"use client";
import Link from "next/link";

export default function Sidebar() {
  const links = [
    "dashboard","accounts","transactions","audit","loans","customers",
    "cards","payments","notifications","reports","branches","employees","settings"
  ];

  return (
    <div style={{width: "200px", background: "#eee", padding: "10px"}}>
      <h3>NexaBank</h3>
      {links.map(l => (
        <div key={l}>
          <Link href={`/${l}`}>{l}</Link>
        </div>
      ))}
    </div>
  );
}
