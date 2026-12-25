package com.android.systemui.screenshot.scroll;

import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.android.internal.util.CallbackRegistry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ImageTileSet {
    public CallbackRegistry mContentListeners;
    public final Handler mHandler;
    public final List mTiles = new ArrayList();
    public final Region mRegion = new Region();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.scroll.ImageTileSet$1, reason: invalid class name */
    public final class AnonymousClass1 extends CallbackRegistry.NotifierCallback {
        public final void onNotifyCallback(Object obj, Object obj2, int i, Object obj3) {
            TiledImageDrawable tiledImageDrawable = ((TiledImageDrawable$$ExternalSyntheticLambda0) obj).f$0;
            RenderNode renderNode = tiledImageDrawable.mNode;
            if (renderNode != null && renderNode.hasDisplayList()) {
                tiledImageDrawable.mNode.discardDisplayList();
            }
            tiledImageDrawable.invalidateSelf();
        }
    }

    public ImageTileSet(Handler handler) {
        this.mHandler = handler;
    }

    public final void addTile(ImageTile imageTile) {
        Handler handler = this.mHandler;
        if (!handler.getLooper().isCurrentThread()) {
            ImageTileSet$$ExternalSyntheticLambda0 imageTileSet$$ExternalSyntheticLambda0 = new ImageTileSet$$ExternalSyntheticLambda0();
            imageTileSet$$ExternalSyntheticLambda0.f$0 = this;
            imageTileSet$$ExternalSyntheticLambda0.f$1 = imageTile;
            VarHandle.storeStoreFence();
            handler.post(imageTileSet$$ExternalSyntheticLambda0);
            return;
        }
        this.mTiles.add(imageTile);
        this.mRegion.op(imageTile.getLocation(), this.mRegion, Region.Op.UNION);
        CallbackRegistry callbackRegistry = this.mContentListeners;
        if (callbackRegistry != null) {
            callbackRegistry.notifyCallbacks(this, 0, (Object) null);
        }
    }

    public final void clear() {
        if (this.mTiles.isEmpty()) {
            return;
        }
        this.mRegion.setEmpty();
        Iterator it = this.mTiles.iterator();
        while (it.hasNext()) {
            ((ImageTile) it.next()).close();
            it.remove();
        }
        CallbackRegistry callbackRegistry = this.mContentListeners;
        if (callbackRegistry != null) {
            callbackRegistry.notifyCallbacks(this, 0, (Object) null);
        }
    }

    public int getBottom() {
        return this.mRegion.getBounds().bottom;
    }

    public Drawable getDrawable() {
        TiledImageDrawable tiledImageDrawable = new TiledImageDrawable();
        tiledImageDrawable.mTiles = this;
        TiledImageDrawable$$ExternalSyntheticLambda0 tiledImageDrawable$$ExternalSyntheticLambda0 = new TiledImageDrawable$$ExternalSyntheticLambda0();
        tiledImageDrawable$$ExternalSyntheticLambda0.f$0 = tiledImageDrawable;
        VarHandle.storeStoreFence();
        if (this.mContentListeners == null) {
            this.mContentListeners = new CallbackRegistry(new AnonymousClass1());
        }
        this.mContentListeners.add(tiledImageDrawable$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        return tiledImageDrawable;
    }

    public Rect getGaps() {
        Region region = new Region();
        region.op(this.mRegion.getBounds(), this.mRegion, Region.Op.DIFFERENCE);
        return region.getBounds();
    }

    public int getHeight() {
        return this.mRegion.getBounds().height();
    }

    public int getLeft() {
        return this.mRegion.getBounds().left;
    }

    public int getRight() {
        return this.mRegion.getBounds().right;
    }

    public int getTop() {
        return this.mRegion.getBounds().top;
    }

    public int getWidth() {
        return this.mRegion.getBounds().width();
    }
}
