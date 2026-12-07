
package tn.esprit.autoloc.service;

public interface ICheckGenericService<T, I> {

    boolean check(T entity, boolean isNew);

}
