# PetCareAthens

Αυτό είναι ένα Spring boot project με στόχο την υλοποίηση μίας εφαρμογής φροντίδας ζώων.
Για να τρέξει η εφαρμογή ακολουθήστε τα παρακάτω βήματα:


  *Βήμα 1:* κατεβάστε τον κώδικα και κατευθυνθείτε στον φάκελο που βρίσκεται το project.
  
  *Βήμα 2:* κατεβάστε το docker αν δεν το έχετε ήδη εγκαταστήσει (λεπτομερείς οδηγίες μπορείτε να βρείτε εδω: https://github.com/WCSCourses/index/blob/main/Docker_guide.md#docker-installation-on-linux)
  
  *Βήμα 3:* τρέξτε την εντολή: docker exec -it petcare-mariadb mariadb -u petcare_user -p petcaredb
  
  *Βήμα 4:* θα σας ζητηθεί ο κωδικός της βάσης. Πληκτρολογήστε: petcare_password
  
  *Βήμα 5:* ξεκινήστε την εφαρμογή τρέχοντας την εντολή: ./mvnw spring-boot:run (σε Windows: ./mvnw.cmd spring-boot:run)
  

Συγχαρητήρια! Η εφαρμογή τρέχει (μάλλον). Μπορείτε να ανοίξετε στο browser σας τον localhost:8080 και να χρησιμοποιήσετε τις παροχές του PetCareAthens.
