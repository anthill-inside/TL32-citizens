package dao;

import model.Person;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//fly.fly2004@gmail.com
//teacher's mail

public class CitizensImpl implements Citizens {

    private List<Person> idList;
    private List<Person> lastNameList;
    private List<Person>  ageList;

    private static Comparator<Person> lastNameComparator;
    private static Comparator<Person> ageComparator;

    static {
        lastNameComparator = (p1,p2) ->{
           int res = p1.getLastName().compareTo(p2.getLastName());
           return res==0?p1.compareTo(p2):res;

        };
        ageComparator = (p1,p2) -> {
            int res = Integer.compare(p1.getAge(), p2.getAge());
            return res==0?p1.compareTo(p2):res;
        };

    }


    public CitizensImpl() {
        idList= new ArrayList<Person>();
        lastNameList= new ArrayList<Person>();
        ageList= new ArrayList<Person>();
    }

    public CitizensImpl(List<Person> citizens) {

//        idList= new ArrayList<Person>(citizens);
//        lastNameList= new ArrayList<Person>(citizens);
//        ageList= new ArrayList<Person>(citizens);
//        Collections.sort(idList);
//        Collections.sort(lastNameList,lastNameComparator);
//        Collections.sort(ageList,ageComparator);
        this();
        for (Person p:citizens){
            addPerson(p);
        }


    }

    @Override
    public boolean addPerson(Person person) {

        if(idList.contains(person)||person==null)
            return false;
        int indexId = Collections.binarySearch(idList,person)*-1-1;
        int indexAge = Collections.binarySearch(ageList,person,ageComparator)*-1-1;
        int indexLastName = Collections.binarySearch(lastNameList,person,lastNameComparator)*-1-1;

        idList.add(indexId,person);
        ageList.add(indexAge,person);
        lastNameList.add(indexLastName,person);
        return true;
    }

    @Override
    public boolean remove(int id) {
        Person person = find(id);
        if(person==null){
            return false;
        }
        idList.remove(Collections.binarySearch(idList,person));
        ageList.remove(Collections.binarySearch(ageList,person,ageComparator));
        lastNameList.remove(Collections.binarySearch(lastNameList,person,lastNameComparator));
        return true;
    }

    @Override
    public Person find(int id) {
        Person mask = new Person(id, null, null, null );
        int index = Collections.binarySearch(idList,mask);
        return index<0?null:idList.get(index);
    }

    @Override
    public Iterable<Person> find(int minAge, int maxAge) {

        //dumb option
//        ArrayList<Person> res = new ArrayList<>();
//        for(Person p:ageList){
//            if(p.getAge() >= minAge && p.getAge()<maxAge){
//                res.add(p);
//            }
//        }
        //return res;

        Person mask1 = new Person(-1, null, null, LocalDate.now().minusYears(maxAge-1) );
        int maxAgeIndex = Collections.binarySearch(ageList,mask1,ageComparator);
        Person mask2 = new Person(-1, null, null, LocalDate.now().minusYears(minAge) );
        int minAgeIndex = Collections.binarySearch(ageList,mask2,ageComparator);
        if(minAgeIndex==maxAgeIndex&&maxAgeIndex<0){
            minAgeIndex = -minAgeIndex-1;
            if(ageList.get(minAgeIndex).getAge()!=minAge)
                return Collections.emptyList();
        }

        maxAgeIndex = maxAgeIndex>=0?maxAgeIndex:-maxAgeIndex-1;
        while(maxAgeIndex!=ageList.size()-1 && ageList.get(maxAgeIndex+1).getAge()<maxAge){
            maxAgeIndex++;
        }

        if(ageList.get(maxAgeIndex).getAge()>=maxAge)maxAgeIndex-=1;

        minAgeIndex = minAgeIndex>=0?minAgeIndex:-minAgeIndex-1;
        while(minAgeIndex!=0 && ageList.get(minAgeIndex-1).getAge()>=minAge){
            minAgeIndex--;
        }

        return ageList.subList(minAgeIndex,maxAgeIndex+1);
    }

    @Override
    public Iterable<Person> find(String lastName) {
        //dumb option
//        ArrayList<Person> res = new ArrayList<>();
//        for(Person p:lastNameList){
//            if(p.getLastName() == lastName ){
//                res.add(p);
//            }
//        }
//        return res;


        Person mask = new Person(-1, null, lastName, null );
        int minLastNameIndex = Collections.binarySearch(lastNameList,mask,lastNameComparator);
        minLastNameIndex = minLastNameIndex<0?minLastNameIndex=-minLastNameIndex-1:minLastNameIndex;
        int maxLastNameIndex = minLastNameIndex;

        if(!lastNameList.get(minLastNameIndex).getLastName().equals(lastName)){
            return Collections.emptyList();
        }

        while(maxLastNameIndex!=lastNameList.size()-1 && lastNameList.get(maxLastNameIndex+1).getLastName().equals(lastName)){
            maxLastNameIndex++;
        }

        while(minLastNameIndex!=0 && lastNameList.get(minLastNameIndex-1).getLastName().equals(lastName)){
            minLastNameIndex--;
        }

        return lastNameList.subList(minLastNameIndex,maxLastNameIndex+1);
    }

    @Override
    public Iterable<Person> getAllPersonsSortedByAge() {
        return ageList;
    }

    @Override
    public Iterable<Person> getAllPersonsSortedById() {
        return idList;
    }

    @Override
    public Iterable<Person> getAllPersonsSortedByLastName() {
        return lastNameList;
    }
    @Override
    public int size(){
        return  idList.size();
    }
}
