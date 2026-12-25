package kotlin.reflect;

import java.util.Collection;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface KClass extends KDeclarationContainer, KAnnotatedElement {
    boolean equals(Object obj);

    /* synthetic */ List getAnnotations();

    Collection<KFunction> getConstructors();

    @Override // kotlin.reflect.KDeclarationContainer
    Collection<KCallable> getMembers();

    Collection<KClass> getNestedClasses();

    Object getObjectInstance();

    String getQualifiedName();

    List<KClass> getSealedSubclasses();

    String getSimpleName();

    List<KType> getSupertypes();

    List<Object> getTypeParameters();

    KVisibility getVisibility();

    boolean isInstance(Object obj);
}
