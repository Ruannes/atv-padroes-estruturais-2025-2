package br.edu.ifpb.padroes.atv1.streamflix.facade;

import br.edu.ifpb.padroes.atv1.streamflix.Video;
import br.edu.ifpb.padroes.atv1.streamflix.auth.AuthenticationService;
import br.edu.ifpb.padroes.atv1.streamflix.converter.VideoConverter;
import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorageProvider;
import br.edu.ifpb.padroes.atv1.streamflix.stream.StreamingService;
import br.edu.ifpb.padroes.atv1.streamflix.subtitle.SubtitleService;

public class StreamflixFacade {

    private final AuthenticationService authService;
    private final VideoConverter converter;
    private final SubtitleService subtitleService;
    private final StreamingService streamingService;

    public StreamflixFacade() {
        this.authService = new AuthenticationService();
        this.converter = new VideoConverter();
        this.subtitleService = new SubtitleService();
        this.streamingService = new StreamingService();
    }


     // Método simples pra o cliente: autentica, baixa, converte, busca legenda e inicia streaming.

    public void watchVideo(String userId, String token, String videoId, String language, VideoStorageProvider storage) {
        if (!authService.authenticate(userId, token)) {
            System.out.println("Acesso negado: usuário não autenticado.");
            return;
        }

        byte[] rawVideo = storage.download(videoId);
        byte[] converted = converter.convert(rawVideo, "MP4");
        String subtitles = subtitleService.getSubtitles(videoId, language);

        Video video = new Video(videoId, "Movie Title", converted);

        br.edu.ifpb.padroes.atv1.streamflix.decorator.VideoComponent component =
                new br.edu.ifpb.padroes.atv1.streamflix.decorator.BasicVideo(video);

// Exemplo de vídeo premium com 3 recursos
        component = new br.edu.ifpb.padroes.atv1.streamflix.decorator.EncryptionDecorator(
                new br.edu.ifpb.padroes.atv1.streamflix.decorator.AnalyticsDecorator(
                        new br.edu.ifpb.padroes.atv1.streamflix.decorator.WatermarkDecorator(component)
                )
        );

        component.play();


        // Demonstração
        System.out.println("Legenda carregada (" + language + "): " + subtitles);

        streamingService.startStream(converted);
    }
}