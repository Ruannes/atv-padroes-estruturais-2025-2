package br.edu.ifpb.padroes.atv1.streamflix.decorator;

public class WatermarkDecorator extends VideoDecorator {

    public WatermarkDecorator(VideoComponent wrappee) {
        super(wrappee);
    }

    @Override
    public void play() {
        System.out.println("[Premium] Aplicando marca d'água...");
        super.play();
    }
}
