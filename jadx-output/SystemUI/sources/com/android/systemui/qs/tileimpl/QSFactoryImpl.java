package com.android.systemui.qs.tileimpl;

import android.util.Log;
import com.android.systemui.plugins.qs.QSFactory;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import dagger.Lazy;
import java.util.Map;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class QSFactoryImpl implements QSFactory {
    public final Provider mCustomTileFactoryProvider;
    public final Lazy mQsHostLazy;
    public final Map mTileMap;

    public QSFactoryImpl(Lazy lazy, Provider provider, Map<String, Provider> map) {
        this.mQsHostLazy = lazy;
        this.mCustomTileFactoryProvider = provider;
        this.mTileMap = map;
    }

    @Override // com.android.systemui.plugins.qs.QSFactory
    public final QSTile createTile(String str) {
        QSTileImpl qSTileImplCreate;
        if (this.mTileMap.containsKey(str)) {
            qSTileImplCreate = (QSTileImpl) ((Provider) this.mTileMap.get(str)).get();
        } else if (str.startsWith("custom(")) {
            qSTileImplCreate = CustomTile.create((CustomTile.Factory) this.mCustomTileFactoryProvider.get(), str, ((QSHost) this.mQsHostLazy.get()).getUserContext());
        } else {
            Log.w("QSFactory", "No stock tile spec: ".concat(str));
            qSTileImplCreate = null;
        }
        if (qSTileImplCreate != null) {
            QSTileImpl.H h = qSTileImplCreate.mHandler;
            h.sendEmptyMessage(12);
            h.sendEmptyMessage(11);
            qSTileImplCreate.setTileSpec(str);
        }
        return qSTileImplCreate;
    }
}
