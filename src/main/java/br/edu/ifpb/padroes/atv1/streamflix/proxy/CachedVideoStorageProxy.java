package br.edu.ifpb.padroes.atv1.streamflix.proxy;

import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorageProvider;

import java.util.HashMap;
import java.util.Map;

public class CachedVideoStorageProxy implements VideoStorageProvider {

    private final VideoStorageProvider realProvider;
    private final Map<String, byte[]> cache;

    public CachedVideoStorageProxy(VideoStorageProvider realProvider) {
        this.realProvider = realProvider;
        this.cache = new HashMap<>();
    }

    @Override
    public byte[] download(String videoId) {
        if (cache.containsKey(videoId)) {
            System.out.println("[Proxy/Cache] Usando cache para o vídeo: " + videoId);
            return cache.get(videoId);
        }

        System.out.println("[Proxy/Cache] Buscando vídeo no serviço externo: " + videoId);
        byte[] data = realProvider.download(videoId);
        cache.put(videoId, data);
        System.out.println("[Proxy/Cache] Vídeo armazenado no cache: " + videoId);

        return data;
    }

    @Override
    public void upload(String videoId, byte[] data) {
        System.out.println("[Proxy/Cache] Upload solicitado: " + videoId + " (invalidando cache)");
        realProvider.upload(videoId, data);

        // invalida cache daquele vídeo
        cache.remove(videoId);
    }
}
