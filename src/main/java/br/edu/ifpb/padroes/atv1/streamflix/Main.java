package br.edu.ifpb.padroes.atv1.streamflix;

import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorageProvider;
import br.edu.ifpb.padroes.atv1.streamflix.storage.adapters.AWSS3StorageAdapter;

public class Main {
    public static void main(String[] args) {
        StreamflixClient client = new StreamflixClient();

        VideoStorageProvider storage = new AWSS3StorageAdapter("videos-bucket");
        client.watchVideo("user1", "token123", "video123", storage);
    }
}
