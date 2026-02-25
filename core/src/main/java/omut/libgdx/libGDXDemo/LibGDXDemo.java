package omut.libgdx.libGDXDemo;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class LibGDXDemo extends ApplicationAdapter {

    private ShapeRenderer shape;
    private float x = 100;
    private float y = 100;
    private float speed = 200;

    @Override
    public void create() {
        shape = new ShapeRenderer();
    }

    @Override
    public void render() {

        float delta = Gdx.graphics.getDeltaTime();

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) x -= speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) x += speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) y += speed * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) y -= speed * delta;

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        shape.begin(ShapeRenderer.ShapeType.Filled);
        shape.setColor(0, 0, 1, 1);
        shape.rect(x, y, 50, 50);
        shape.end();
    }

    @Override
    public void dispose() {
        shape.dispose();
    }
}