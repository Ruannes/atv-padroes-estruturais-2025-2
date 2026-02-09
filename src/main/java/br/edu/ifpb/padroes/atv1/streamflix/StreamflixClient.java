package br.edu.ifpb.padroes.atv1.streamflix;

import br.edu.ifpb.padroes.atv1.streamflix.facade.StreamflixFacade;
import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorageProvider;

public class StreamflixClient {

    private final StreamflixFacade facade;

    public StreamflixClient() {
        this.facade = new StreamflixFacade();
    }

    public void watchVideo(String userId, String token, String videoId, VideoStorageProvider storage) {
        facade.watchVideo(userId, token, videoId, "pt-BR", storage);
    }
}
