package com.example.compressor.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.compressor.service.RleCompressorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

//Mettre dans le header l'algo de compression utilisé pour router directement ver sle bon algo de decompression


@RestController
@RequestMapping("api/v1/compression-rle")
public class RleCompressorController {

    private final RleCompressorService rleCompressorService;

    public RleCompressorController(RleCompressorService rleCompressorService) {
        this.rleCompressorService = rleCompressorService;
    }

    @PostMapping("/compress")
    public ResponseEntity<byte[]> compress(@RequestParam("file") MultipartFile file ) throws Exception {

        byte[] data = file.getBytes(); // Charge tout en mémoire
        return ResponseEntity.ok(rleCompressorService.compress(data));
    }

    @PostMapping("/decompress")
    public ResponseEntity<byte[]> decompress(@RequestParam("file") MultipartFile file ) throws Exception {

        byte[] data = file.getBytes(); // Charge tout en mémoire
        return ResponseEntity.ok(rleCompressorService.decompress(data));
    }

    
    
    
}
