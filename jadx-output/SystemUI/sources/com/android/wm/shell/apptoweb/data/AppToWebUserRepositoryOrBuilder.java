package com.android.wm.shell.apptoweb.data;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface AppToWebUserRepositoryOrBuilder extends MessageLiteOrBuilder {
    String getFirstRunPromptAckedPackages(int i);

    ByteString getFirstRunPromptAckedPackagesBytes(int i);

    int getFirstRunPromptAckedPackagesCount();

    List<String> getFirstRunPromptAckedPackagesList();
}
