package br.edu.ifpb.padroes.atv1.streamflix;

import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorageProvider;
import br.edu.ifpb.padroes.atv1.streamflix.storage.adapters.AWSS3StorageAdapter;

public class Main {
    public static void main(String[] args) {
        StreamflixClient client = new StreamflixClient();

        VideoStorageProvider storageReal = new AWSS3StorageAdapter("videos-bucket");
        VideoStorageProvider storageComCache = new br.edu.ifpb.padroes.atv1.streamflix.proxy.CachedVideoStorageProxy(storageReal);

//      Chama duas vezes o mesmo vídeo pra ver o cache funcionando
        client.watchVideo("user1", "token123", "video123", storageComCache);
        client.watchVideo("user1", "token123", "video123", storageComCache);

    }
}
