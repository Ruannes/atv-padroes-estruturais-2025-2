package br.edu.ifpb.padroes.atv1.streamflix.decorator;

public class AnalyticsDecorator extends VideoDecorator {

    public AnalyticsDecorator(VideoComponent wrappee) {
        super(wrappee);
    }

    @Override
    public void play() {
        System.out.println("[Premium] Registrando estatísticas de visualização...");
        super.play();
    }
}
