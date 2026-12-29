package view;

import dto.GameState;

public interface Renderer {
    void beginRender();
    void gameloopRender(GameState gameState);
    void endgameRender(GameState gameState);
    void wrongInputRender();
}
