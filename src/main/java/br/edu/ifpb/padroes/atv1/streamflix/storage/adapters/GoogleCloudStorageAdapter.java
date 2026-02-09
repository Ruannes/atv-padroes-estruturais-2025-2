package br.edu.ifpb.padroes.atv1.streamflix.storage.adapters;

import br.edu.ifpb.padroes.atv1.streamflix.services.GoogleCloudStorage;
import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorageProvider;

public class GoogleCloudStorageAdapter implements VideoStorageProvider {

    private final GoogleCloudStorage gcsService;
    private final String projectId;

    public GoogleCloudStorageAdapter(String projectId) {
        this.gcsService = new GoogleCloudStorage();
        this.projectId = projectId;
    }

    @Override
    public byte[] download(String videoId) {
        return gcsService.retrieveFile(projectId, videoId);
    }

    @Override
    public void upload(String videoId, byte[] data) {
        gcsService.storeFile(projectId, videoId, data);
    }
}
