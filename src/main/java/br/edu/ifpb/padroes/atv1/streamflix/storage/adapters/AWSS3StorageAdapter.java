package br.edu.ifpb.padroes.atv1.streamflix.storage.adapters;

import br.edu.ifpb.padroes.atv1.streamflix.services.AWSS3Service;
import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorageProvider;

public class AWSS3StorageAdapter implements VideoStorageProvider {

    private final AWSS3Service s3Service;
    private final String bucketName;

    public AWSS3StorageAdapter(String bucketName) {
        this.s3Service = new AWSS3Service();
        this.bucketName = bucketName;
    }

    @Override
    public byte[] download(String videoId) {
        return s3Service.downloadFromS3(bucketName, videoId);
    }

    @Override
    public void upload(String videoId, byte[] data) {
        s3Service.uploadToS3(bucketName, videoId, data);
    }
}
