package br.edu.ifpb.padroes.atv1.streamflix.decorator;

public abstract class VideoDecorator implements VideoComponent {

    protected final VideoComponent wrappee;

    protected VideoDecorator(VideoComponent wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void play() {
        wrappee.play();
    }
}
