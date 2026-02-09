package br.edu.ifpb.padroes.atv1.streamflix.decorator;

public class EncryptionDecorator extends VideoDecorator {

    public EncryptionDecorator(VideoComponent wrappee) {
        super(wrappee);
    }

    @Override
    public void play() {
        System.out.println("[Premium] Ativando criptografia do vídeo...");
        super.play();
    }
}
