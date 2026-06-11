package com.example.compressor.service;

import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;

import com.example.compressor.Compressor;

@Service
public class RleCompressorService implements Compressor {
    
    @Override
    public byte[] compress(byte[] data) {

        ByteArrayOutputStream arr = new ByteArrayOutputStream();  

        int count = 1;

        for (int i = 0; i < data.length; i++) {
            byte oct = data[i];
            if ( i + 1 < data.length && oct == data[i + 1] ) { // i + 1 < data.length assure qu'on ne compare pas un octet avec le prochain si on est à la fin de la liste
                count++;
            } else {
                if (count > 255) {
                    for (int j = 0; j < (count / 255); j++) {
                        arr.write(255);
                        arr.write(oct);
                    }
                    if ((count % 255) > 0) {
                        arr.write(count % 255);
                        arr.write(oct);
                    }
                    count = 1;     
                } else {
                    arr.write(count);
                    arr.write(oct);
                    count = 1;
                } 
            }
        }

            byte[] result = arr.toByteArray(); 
            
            return result;
    }

    @Override
    public byte[] decompress(byte[] data) {

        ByteArrayOutputStream arrD = new ByteArrayOutputStream();

            for (int i = 0; i < data.length; i += 2) {
                // byte oct = result[i];
                //On doit signer l'octer pour lui donner la page 0 _ 255 et non -128 _ 127
                int oct = data[i] & 0xFF;
                
                for (int j = 0; j < oct; j++) {
                    arrD.write(data[i + 1]);
                }
            }

            byte[] result = arrD.toByteArray();

            return result;
    }
    
}
