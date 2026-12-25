package androidx.media3.session;

import android.os.Bundle;
import com.google.common.base.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerStub$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    public /* synthetic */ MediaControllerStub$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        Bundle bundle = (Bundle) obj;
        switch (i) {
        }
        return CommandButton.fromBundle(i2, bundle);
    }
}
