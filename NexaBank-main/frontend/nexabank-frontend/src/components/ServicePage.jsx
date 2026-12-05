"use client";

import { useEffect, useState } from "react";
import { useSession } from "next-auth/react";
import { apiRequest } from "../lib/apiClient";

export default function ServicePage({ title, endpoint, requiresAuth = true }) {
  const { data: session, status } = useSession();
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    if (status === "loading") return;
    if (requiresAuth && !session?.accessToken) {
      setLoading(false);
      return;
    }

    let isMounted = true;

    async function load() {
      try {
        setLoading(true);
        setError("");
        const response = await apiRequest(endpoint, {}, session?.accessToken);
        const payload = await response.json();
        if (isMounted) setData(payload);
      } catch (err) {
        if (isMounted) setError(err.message || "Failed to load data");
      } finally {
        if (isMounted) setLoading(false);
      }
    }

    load();

    return () => {
      isMounted = false;
    };
  }, [endpoint, requiresAuth, session, status]);

  if (status === "loading" || loading) {
    return <h1>{title}: Loading...</h1>;
  }

  if (requiresAuth && !session?.accessToken) {
    return <h1>{title}: Please login first.</h1>;
  }

  return (
    <div>
      <h1>{title}</h1>
      <p>
        Backend endpoint: <code>{endpoint}</code>
      </p>
      {error ? (
        <p style={{ color: "red" }}>Error: {error}</p>
      ) : (
        <pre style={{ whiteSpace: "pre-wrap", wordBreak: "break-word" }}>
          {JSON.stringify(data, null, 2)}
        </pre>
      )}
    </div>
  );
}

