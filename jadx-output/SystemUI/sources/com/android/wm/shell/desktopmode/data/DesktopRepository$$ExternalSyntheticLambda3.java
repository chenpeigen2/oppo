package com.android.wm.shell.desktopmode.data;

import com.android.wm.shell.desktopmode.data.DesktopRepository;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopRepository$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DesktopRepository$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Integer.valueOf(((Desk) obj).getDeskId());
            case 1:
                return Boolean.valueOf(DesktopRepository.MultiDesktopData.getAllActiveDesks$lambda$12((DesktopDisplay) obj));
            case 2:
                return DesktopRepository.MultiDesktopData.getAllActiveDesks$lambda$14((DesktopDisplay) obj);
            case 3:
                return DesktopRepository.MultiDesktopData.forAllDesks$lambda$21((DesktopDisplay) obj);
            case 4:
                return DesktopRepository.MultiDesktopData.desksSequence$lambda$23((DesktopDisplay) obj);
            case 5:
                return Integer.valueOf(((Desk) obj).getDeskId());
            default:
                return ((Desk) obj).deepCopy();
        }
    }
}
