
import Sidebar from "../src/components/Sidebar";
import Providers from "./providers";

export default function RootLayout({ children }) {
  return (
    <html>
      <body style={{ display: "flex" }}>
        <Providers>
          <Sidebar />
          <div style={{ marginLeft: "20px" }}>{children}</div>
        </Providers>
      </body>
    </html>
  );
}

