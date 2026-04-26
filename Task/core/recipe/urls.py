from django.urls import path
from . import views

urlpatterns = [
    path('', views.recipes, name='recipes'),
    path('home/', views.home, name='home'),
    path('generate-pdf/', views.generate_pdf, name='generate_pdf'),
    path('update/<int:id>/', views.update_recipe, name='update_recipe'),
    path('delete/<int:id>/', views.delete_recipe, name='delete_recipe'),
    path('generate-pdf/', views.generate_pdf, name='generate_pdf'),

]
