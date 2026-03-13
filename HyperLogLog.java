import java.nio.charset.StandardCharsets;

public class HyperLogLog {

        private final int b;
        private final int m;
        private final double alphaM;
        private final byte[] registers;

        public HyperLogLog(int b) {
            if (b < 4 || b > 16) throw new IllegalArgumentException("b değeri 4 ile 16 arasında olmalıdır.");
            this.b = b;
            this.m = 1 << b;
            this.registers = new byte[m];
            this.alphaM = calculateAlpha(m);
        }

        private double calculateAlpha(int m) {
            switch (m) {
                case 16: return 0.673;
                case 32: return 0.697;
                case 64: return 0.709;
                default: return 0.7213 / (1.0 + 1.079 / m);
            }
        }

        public void add(String element) {
            int x = HashUtil.murmur3(element.getBytes(StandardCharsets.UTF_8));

            int j = x >>> (32 - b);
            int w = x << b;

            int rho = Integer.numberOfLeadingZeros(w) + 1;

            if (rho > (32 - b) + 1) {
                rho = (32 - b) + 1;
            }

            registers[j] = (byte) Math.max(registers[j], rho);
        }

        public long count() {
            double z = 0.0;
            int zeroRegisters = 0;

            for (int i = 0; i < m; i++) {
                z += 1.0 / (1 << registers[i]);
                if (registers[i] == 0) {
                    zeroRegisters++;
                }
            }

            double e = alphaM * m * m / z;

            if (e <= 2.5 * m) {
                if (zeroRegisters > 0) {
                    e = m * Math.log((double) m / zeroRegisters);
                }
            } else if (e > (1.0 / 30.0) * 4294967296.0) {
                e = -4294967296.0 * Math.log(1.0 - (e / 4294967296.0));
            }

            return Math.round(e);
        }

        public void merge(HyperLogLog other) {
            if (this.m != other.m) {
                throw new IllegalArgumentException("Farklı kova boyutlarına (m) sahip yapılar birleştirilemez.");
            }
            for (int i = 0; i < m; i++) {
                this.registers[i] = (byte) Math.max(this.registers[i], other.registers[i]);
            }
        }
}