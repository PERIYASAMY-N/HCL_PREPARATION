update employees set designation='Senior Software Engineer',salary=salary+(0.12*salary)
where designation='Software Engineer' and experience_years>=5;