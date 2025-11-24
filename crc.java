import java.io.*;

class Crc {
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] data;
        int[] divisor;
        int[] div;
        int[] rem;
        int[] crc;
        int data_bits, divisor_bits, tot_length;

        System.out.print("Enter number of data bits: ");
        data_bits = Integer.parseInt(br.readLine());
        data = new int[data_bits];

        System.out.println("Enter data bits (0 or 1): ");
        for (int i = 0; i < data_bits; i++)
            data[i] = Integer.parseInt(br.readLine());

        System.out.print("Enter number of bits in divisor (usually 17 for CRC-CCITT): ");
        divisor_bits = Integer.parseInt(br.readLine());
        divisor = new int[divisor_bits];

        System.out.println("Enter divisor bits (polynomial): ");
        for (int i = 0; i < divisor_bits; i++)
            divisor[i] = Integer.parseInt(br.readLine());

        tot_length = data_bits + divisor_bits - 1;
        div = new int[tot_length];
        rem = new int[tot_length];
        crc = new int[tot_length];

        // Append zeros to data for division
        for (int i = 0; i < data_bits; i++)
            div[i] = data[i];
        for (int i = data_bits; i < tot_length; i++)
            div[i] = 0;

        System.out.print("Dividend (after appending zeros): ");
        for (int i = 0; i < tot_length; i++)
            System.out.print(div[i]);
        System.out.println();

        // Initialize remainder
        for (int i = 0; i < tot_length; i++)
            rem[i] = div[i];
        
        // Divide to get remainder
        rem = divide(div, divisor, rem);

        // Generate final CRC code by XOR with remainder
        for (int i = 0; i < tot_length; i++)
            crc[i] = div[i] ^ rem[i];

        System.out.print("CRC code: ");
        for (int i = 0; i < tot_length; i++)
            System.out.print(crc[i]);
        System.out.println();

        // Now check for error by taking input of crc code (data + crc)
        System.out.println("Enter CRC code of " + tot_length + " bits to check for errors: ");
        for (int i = 0; i < tot_length; i++)
            crc[i] = Integer.parseInt(br.readLine());

        for (int i = 0; i < tot_length; i++)
            rem[i] = crc[i];

        rem = divide(crc, divisor, rem);

        boolean error = false;
        for (int i = 0; i < tot_length; i++) {
            if (rem[i] != 0) {
                error = true;
                break;
            }
        }
        if (error)
            System.out.println("Error detected in received code!");
        else
            System.out.println("No error detected.");
    }

    static int[] divide(int div[], int divisor[], int rem[]) {
        int cur = 0;
        while (true) {
            for (int i = 0; i < divisor.length; i++)
                rem[cur + i] = rem[cur + i] ^ divisor[i];

            while (cur < rem.length && rem[cur] == 0)
                cur++;

            if ((rem.length - cur) < divisor.length)
                break;
        }
        return rem;
    }
}
